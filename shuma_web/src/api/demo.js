import Api from "@/request/index";

/**
 * @param {*} params
 * @returns
 */
export function getJson(params) {
  return Api.get("/api/json", params);
}

export default {
  getJson,
};
